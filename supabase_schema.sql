-- QuoteVault Database Schema for Supabase
-- Run this script in your Supabase SQL Editor

-- Enable UUID extension
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- ============================================
-- 1. CATEGORIES TABLE
-- ============================================
CREATE TABLE IF NOT EXISTS categories (
    id BIGSERIAL PRIMARY KEY,
    name TEXT NOT NULL UNIQUE,
    description TEXT,
    icon TEXT,
    created_at TIMESTAMPTZ DEFAULT NOW()
);

-- Insert default categories
INSERT INTO categories (name, description, icon) VALUES
    ('Motivation', 'Inspirational quotes to keep you going', '💪'),
    ('Love', 'Quotes about love and relationships', '❤️'),
    ('Success', 'Wisdom about achieving success', '🎯'),
    ('Wisdom', 'Timeless wisdom and life lessons', '🧠'),
    ('Humor', 'Funny and lighthearted quotes', '😄')
ON CONFLICT (name) DO NOTHING;

-- ============================================
-- 2. QUOTES TABLE
-- ============================================
CREATE TABLE IF NOT EXISTS quotes (
    id BIGSERIAL PRIMARY KEY,
    text TEXT NOT NULL,
    author TEXT,
    category_id BIGINT REFERENCES categories(id) ON DELETE SET NULL,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    is_active BOOLEAN DEFAULT TRUE
);

-- Create index for faster searches
CREATE INDEX IF NOT EXISTS idx_quotes_category ON quotes(category_id);
CREATE INDEX IF NOT EXISTS idx_quotes_author ON quotes(author);
CREATE INDEX IF NOT EXISTS idx_quotes_text ON quotes USING gin(to_tsvector('english', text));

-- ============================================
-- 3. USER PROFILES TABLE
-- ============================================
CREATE TABLE IF NOT EXISTS user_profiles (
    id UUID PRIMARY KEY REFERENCES auth.users(id) ON DELETE CASCADE,
    display_name TEXT,
    avatar_url TEXT,
    bio TEXT,
    theme_preference TEXT DEFAULT 'system', -- 'light', 'dark', 'system'
    font_size TEXT DEFAULT 'medium', -- 'small', 'medium', 'large'
    notification_time TIME DEFAULT '09:00:00',
    notifications_enabled BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW()
);

-- Enable Row Level Security
ALTER TABLE user_profiles ENABLE ROW LEVEL SECURITY;

-- Users can only read and update their own profile
CREATE POLICY "Users can read own profile"
    ON user_profiles FOR SELECT
    USING (auth.uid() = id);

CREATE POLICY "Users can update own profile"
    ON user_profiles FOR UPDATE
    USING (auth.uid() = id);

CREATE POLICY "Users can insert own profile"
    ON user_profiles FOR INSERT
    WITH CHECK (auth.uid() = id);

-- ============================================
-- 4. USER FAVORITES TABLE
-- ============================================
CREATE TABLE IF NOT EXISTS user_favorites (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES auth.users(id) ON DELETE CASCADE,
    quote_id BIGINT NOT NULL REFERENCES quotes(id) ON DELETE CASCADE,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    UNIQUE(user_id, quote_id)
);

-- Enable Row Level Security
ALTER TABLE user_favorites ENABLE ROW LEVEL SECURITY;

-- Users can only manage their own favorites
CREATE POLICY "Users can read own favorites"
    ON user_favorites FOR SELECT
    USING (auth.uid() = user_id);

CREATE POLICY "Users can insert own favorites"
    ON user_favorites FOR INSERT
    WITH CHECK (auth.uid() = user_id);

CREATE POLICY "Users can delete own favorites"
    ON user_favorites FOR DELETE
    USING (auth.uid() = user_id);

-- Create index for faster lookups
CREATE INDEX IF NOT EXISTS idx_favorites_user ON user_favorites(user_id);
CREATE INDEX IF NOT EXISTS idx_favorites_quote ON user_favorites(quote_id);

-- ============================================
-- 5. COLLECTIONS TABLE
-- ============================================
CREATE TABLE IF NOT EXISTS collections (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES auth.users(id) ON DELETE CASCADE,
    name TEXT NOT NULL,
    description TEXT,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW()
);

-- Enable Row Level Security
ALTER TABLE collections ENABLE ROW LEVEL SECURITY;

-- Users can only manage their own collections
CREATE POLICY "Users can read own collections"
    ON collections FOR SELECT
    USING (auth.uid() = user_id);

CREATE POLICY "Users can insert own collections"
    ON collections FOR INSERT
    WITH CHECK (auth.uid() = user_id);

CREATE POLICY "Users can update own collections"
    ON collections FOR UPDATE
    USING (auth.uid() = user_id);

CREATE POLICY "Users can delete own collections"
    ON collections FOR DELETE
    USING (auth.uid() = user_id);

-- Create index
CREATE INDEX IF NOT EXISTS idx_collections_user ON collections(user_id);

-- ============================================
-- 6. COLLECTION QUOTES TABLE (Many-to-Many)
-- ============================================
CREATE TABLE IF NOT EXISTS collection_quotes (
    id BIGSERIAL PRIMARY KEY,
    collection_id BIGINT NOT NULL REFERENCES collections(id) ON DELETE CASCADE,
    quote_id BIGINT NOT NULL REFERENCES quotes(id) ON DELETE CASCADE,
    added_at TIMESTAMPTZ DEFAULT NOW(),
    UNIQUE(collection_id, quote_id)
);

-- Enable Row Level Security
ALTER TABLE collection_quotes ENABLE ROW LEVEL SECURITY;

-- Users can only manage quotes in their own collections
CREATE POLICY "Users can read own collection quotes"
    ON collection_quotes FOR SELECT
    USING (
        EXISTS (
            SELECT 1 FROM collections
            WHERE collections.id = collection_quotes.collection_id
            AND collections.user_id = auth.uid()
        )
    );

CREATE POLICY "Users can insert into own collections"
    ON collection_quotes FOR INSERT
    WITH CHECK (
        EXISTS (
            SELECT 1 FROM collections
            WHERE collections.id = collection_quotes.collection_id
            AND collections.user_id = auth.uid()
        )
    );

CREATE POLICY "Users can delete from own collections"
    ON collection_quotes FOR DELETE
    USING (
        EXISTS (
            SELECT 1 FROM collections
            WHERE collections.id = collection_quotes.collection_id
            AND collections.user_id = auth.uid()
        )
    );

-- Create indexes
CREATE INDEX IF NOT EXISTS idx_collection_quotes_collection ON collection_quotes(collection_id);
CREATE INDEX IF NOT EXISTS idx_collection_quotes_quote ON collection_quotes(quote_id);

-- ============================================
-- 7. QUOTE OF THE DAY TABLE
-- ============================================
CREATE TABLE IF NOT EXISTS quote_of_the_day (
    id BIGSERIAL PRIMARY KEY,
    quote_id BIGINT NOT NULL REFERENCES quotes(id) ON DELETE CASCADE,
    date DATE NOT NULL UNIQUE,
    created_at TIMESTAMPTZ DEFAULT NOW()
);

-- Public read access for quote of the day
ALTER TABLE quote_of_the_day ENABLE ROW LEVEL SECURITY;

CREATE POLICY "Anyone can read quote of the day"
    ON quote_of_the_day FOR SELECT
    TO authenticated
    USING (true);

-- Create index
CREATE INDEX IF NOT EXISTS idx_qotd_date ON quote_of_the_day(date);

-- ============================================
-- 8. FUNCTIONS
-- ============================================

-- Function to automatically update updated_at timestamp
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = NOW();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Apply trigger to user_profiles
CREATE TRIGGER update_user_profiles_updated_at
    BEFORE UPDATE ON user_profiles
    FOR EACH ROW
    EXECUTE FUNCTION update_updated_at_column();

-- Apply trigger to collections
CREATE TRIGGER update_collections_updated_at
    BEFORE UPDATE ON collections
    FOR EACH ROW
    EXECUTE FUNCTION update_updated_at_column();

-- Function to create user profile automatically when a user signs up
CREATE OR REPLACE FUNCTION public.handle_new_user()
RETURNS TRIGGER AS $$
BEGIN
    INSERT INTO public.user_profiles (id, display_name, avatar_url)
    VALUES (
        NEW.id,
        COALESCE(NEW.raw_user_meta_data->>'display_name', split_part(NEW.email, '@', 1)),
        NEW.raw_user_meta_data->>'avatar_url'
    );
    RETURN NEW;
END;
$$ LANGUAGE plpgsql SECURITY DEFINER;

-- Trigger to create profile on user signup
DROP TRIGGER IF EXISTS on_auth_user_created ON auth.users;
CREATE TRIGGER on_auth_user_created
    AFTER INSERT ON auth.users
    FOR EACH ROW
    EXECUTE FUNCTION public.handle_new_user();

-- Function to get random quote of the day
CREATE OR REPLACE FUNCTION get_or_create_quote_of_the_day()
RETURNS BIGINT AS $$
DECLARE
    today_date DATE := CURRENT_DATE;
    selected_quote_id BIGINT;
BEGIN
    -- Try to get existing quote of the day
    SELECT quote_id INTO selected_quote_id
    FROM quote_of_the_day
    WHERE date = today_date;
    
    -- If not found, select a random quote and insert
    IF selected_quote_id IS NULL THEN
        SELECT id INTO selected_quote_id
        FROM quotes
        WHERE is_active = TRUE
        ORDER BY RANDOM()
        LIMIT 1;
        
        INSERT INTO quote_of_the_day (quote_id, date)
        VALUES (selected_quote_id, today_date)
        ON CONFLICT (date) DO NOTHING;
    END IF;
    
    RETURN selected_quote_id;
END;
$$ LANGUAGE plpgsql;

-- ============================================
-- 9. VIEWS
-- ============================================

-- View for quotes with category info
CREATE OR REPLACE VIEW quotes_with_category AS
SELECT 
    q.id,
    q.text,
    q.author,
    q.created_at,
    c.id as category_id,
    c.name as category_name,
    c.icon as category_icon
FROM quotes q
LEFT JOIN categories c ON q.category_id = c.id
WHERE q.is_active = TRUE;

-- ============================================
-- COMPLETION MESSAGE
-- ============================================
DO $$
BEGIN
    RAISE NOTICE '✅ QuoteVault schema created successfully!';
    RAISE NOTICE '📊 Next step: Run supabase_seed_quotes.sql to populate quotes';
END $$;
