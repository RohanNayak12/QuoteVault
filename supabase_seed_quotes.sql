-- QuoteVault - Seed Data (100+ Quotes)
-- Run this AFTER running supabase_schema.sql

-- ============================================
-- MOTIVATION QUOTES (Category ID: 1)
-- ============================================
INSERT INTO quotes (text, author, category_id) VALUES
('The only way to do great work is to love what you do.', 'Steve Jobs', 1),
('Believe you can and you''re halfway there.', 'Theodore Roosevelt', 1),
('Don''t watch the clock; do what it does. Keep going.', 'Sam Levenson', 1),
('The future belongs to those who believe in the beauty of their dreams.', 'Eleanor Roosevelt', 1),
('It does not matter how slowly you go as long as you do not stop.', 'Confucius', 1),
('Everything you''ve ever wanted is on the other side of fear.', 'George Addair', 1),
('Success is not final, failure is not fatal: it is the courage to continue that counts.', 'Winston Churchill', 1),
('Hardships often prepare ordinary people for an extraordinary destiny.', 'C.S. Lewis', 1),
('Believe in yourself. You are braver than you think, more talented than you know, and capable of more than you imagine.', 'Roy T. Bennett', 1),
('I learned that courage was not the absence of fear, but the triumph over it.', 'Nelson Mandela', 1),
('Your limitation—it''s only your imagination.', 'Unknown', 1),
('Push yourself, because no one else is going to do it for you.', 'Unknown', 1),
('Great things never come from comfort zones.', 'Unknown', 1),
('Dream it. Wish it. Do it.', 'Unknown', 1),
('Success doesn''t just find you. You have to go out and get it.', 'Unknown', 1),
('The harder you work for something, the greater you''ll feel when you achieve it.', 'Unknown', 1),
('Dream bigger. Do bigger.', 'Unknown', 1),
('Don''t stop when you''re tired. Stop when you''re done.', 'Unknown', 1),
('Wake up with determination. Go to bed with satisfaction.', 'Unknown', 1),
('Do something today that your future self will thank you for.', 'Unknown', 1),
('Little things make big days.', 'Unknown', 1),
('It''s going to be hard, but hard does not mean impossible.', 'Unknown', 1),
('Don''t wait for opportunity. Create it.', 'Unknown', 1),
('Sometimes we''re tested not to show our weaknesses, but to discover our strengths.', 'Unknown', 1),
('The key to success is to focus on goals, not obstacles.', 'Unknown', 1);

-- ============================================
-- LOVE QUOTES (Category ID: 2)
-- ============================================
INSERT INTO quotes (text, author, category_id) VALUES
('The best thing to hold onto in life is each other.', 'Audrey Hepburn', 2),
('Love is composed of a single soul inhabiting two bodies.', 'Aristotle', 2),
('Being deeply loved by someone gives you strength, while loving someone deeply gives you courage.', 'Lao Tzu', 2),
('We are most alive when we''re in love.', 'John Updike', 2),
('The only thing we never get enough of is love; and the only thing we never give enough of is love.', 'Henry Miller', 2),
('You know you''re in love when you can''t fall asleep because reality is finally better than your dreams.', 'Dr. Seuss', 2),
('Love is like the wind, you can''t see it but you can feel it.', 'Nicholas Sparks', 2),
('Love is not about how much you say "I love you," but how much you can prove that it''s true.', 'Unknown', 2),
('In all the world, there is no heart for me like yours. In all the world, there is no love for you like mine.', 'Maya Angelou', 2),
('Love recognizes no barriers. It jumps hurdles, leaps fences, penetrates walls to arrive at its destination full of hope.', 'Maya Angelou', 2),
('Where there is love there is life.', 'Mahatma Gandhi', 2),
('Love is friendship that has caught fire.', 'Ann Landers', 2),
('To love and be loved is to feel the sun from both sides.', 'David Viscott', 2),
('The greatest happiness of life is the conviction that we are loved.', 'Victor Hugo', 2),
('I have found the paradox, that if you love until it hurts, there can be no more hurt, only more love.', 'Mother Teresa', 2),
('Love is when the other person''s happiness is more important than your own.', 'H. Jackson Brown Jr.', 2),
('The best and most beautiful things in this world cannot be seen or even heard, but must be felt with the heart.', 'Helen Keller', 2),
('Life without love is like a tree without blossoms or fruit.', 'Khalil Gibran', 2),
('Love is the beauty of the soul.', 'Saint Augustine', 2),
('Love cures people - both the ones who give it and the ones who receive it.', 'Karl Menninger', 2);

-- ============================================
-- SUCCESS QUOTES (Category ID: 3)
-- ============================================
INSERT INTO quotes (text, author, category_id) VALUES
('Success is not the key to happiness. Happiness is the key to success. If you love what you are doing, you will be successful.', 'Albert Schweitzer', 3),
('Success usually comes to those who are too busy to be looking for it.', 'Henry David Thoreau', 3),
('Don''t be afraid to give up the good to go for the great.', 'John D. Rockefeller', 3),
('I find that the harder I work, the more luck I seem to have.', 'Thomas Jefferson', 3),
('Success is walking from failure to failure with no loss of enthusiasm.', 'Winston Churchill', 3),
('The way to get started is to quit talking and begin doing.', 'Walt Disney', 3),
('The successful warrior is the average man, with laser-like focus.', 'Bruce Lee', 3),
('Opportunities don''t happen. You create them.', 'Chris Grosser', 3),
('Don''t let yesterday take up too much of today.', 'Will Rogers', 3),
('You learn more from failure than from success. Don''t let it stop you. Failure builds character.', 'Unknown', 3),
('If you are working on something that you really care about, you don''t have to be pushed. The vision pulls you.', 'Steve Jobs', 3),
('People who are crazy enough to think they can change the world, are the ones who do.', 'Rob Siltanen', 3),
('Failure will never overtake me if my determination to succeed is strong enough.', 'Og Mandino', 3),
('We may encounter many defeats but we must not be defeated.', 'Maya Angelou', 3),
('Knowing is not enough; we must apply. Wishing is not enough; we must do.', 'Johann Wolfgang Von Goethe', 3),
('Success is not in what you have, but who you are.', 'Bo Bennett', 3),
('The only limit to our realization of tomorrow will be our doubts of today.', 'Franklin D. Roosevelt', 3),
('It is better to fail in originality than to succeed in imitation.', 'Herman Melville', 3),
('Successful people do what unsuccessful people are not willing to do.', 'Jim Rohn', 3),
('The road to success and the road to failure are almost exactly the same.', 'Colin R. Davis', 3),
('I never dreamed about success. I worked for it.', 'Estée Lauder', 3),
('Success seems to be connected with action. Successful people keep moving.', 'Conrad Hilton', 3),
('The secret of success is to do the common thing uncommonly well.', 'John D. Rockefeller Jr.', 3);

-- ============================================
-- WISDOM QUOTES (Category ID: 4)
-- ============================================
INSERT INTO quotes (text, author, category_id) VALUES
('The only true wisdom is in knowing you know nothing.', 'Socrates', 4),
('The journey of a thousand miles begins with one step.', 'Lao Tzu', 4),
('In the middle of difficulty lies opportunity.', 'Albert Einstein', 4),
('Turn your wounds into wisdom.', 'Oprah Winfrey', 4),
('Yesterday is history, tomorrow is a mystery, today is a gift of God, which is why we call it the present.', 'Bill Keane', 4),
('Life is 10% what happens to you and 90% how you react to it.', 'Charles R. Swindoll', 4),
('An unexamined life is not worth living.', 'Socrates', 4),
('The only impossible journey is the one you never begin.', 'Tony Robbins', 4),
('The greatest glory in living lies not in never falling, but in rising every time we fall.', 'Nelson Mandela', 4),
('The purpose of our lives is to be happy.', 'Dalai Lama', 4),
('Life is what happens when you''re busy making other plans.', 'John Lennon', 4),
('May you live every day of your life.', 'Jonathan Swift', 4),
('Life itself is the most wonderful fairy tale.', 'Hans Christian Andersen', 4),
('Do not let making a living prevent you from making a life.', 'John Wooden', 4),
('Life is either a daring adventure or nothing at all.', 'Helen Keller', 4),
('The mind is everything. What you think you become.', 'Buddha', 4),
('The best time to plant a tree was 20 years ago. The second best time is now.', 'Chinese Proverb', 4),
('Your time is limited, don''t waste it living someone else''s life.', 'Steve Jobs', 4),
('If life were predictable it would cease to be life, and be without flavor.', 'Eleanor Roosevelt', 4),
('In order to write about life first you must live it.', 'Ernest Hemingway', 4),
('The big lesson in life, baby, is never be scared of anyone or anything.', 'Frank Sinatra', 4),
('Not how long, but how well you have lived is the main thing.', 'Seneca', 4),
('Knowledge speaks, but wisdom listens.', 'Jimi Hendrix', 4),
('The wise man does at once what the fool does finally.', 'Baltasar Gracian', 4),
('We cannot solve problems with the kind of thinking we employed when we came up with them.', 'Albert Einstein', 4);

-- ============================================
-- HUMOR QUOTES (Category ID: 5)
-- ============================================
INSERT INTO quotes (text, author, category_id) VALUES
('I''m not superstitious, but I am a little stitious.', 'Michael Scott', 5),
('The difference between stupidity and genius is that genius has its limits.', 'Albert Einstein', 5),
('All you need is love. But a little chocolate now and then doesn''t hurt.', 'Charles M. Schulz', 5),
('I find television very educating. Every time somebody turns on the set, I go into the other room and read a book.', 'Groucho Marx', 5),
('I am so clever that sometimes I don''t understand a single word of what I am saying.', 'Oscar Wilde', 5),
('People say nothing is impossible, but I do nothing every day.', 'A.A. Milne', 5),
('Life is short. Smile while you still have teeth.', 'Unknown', 5),
('I''m not lazy, I''m on energy-saving mode.', 'Unknown', 5),
('Why don''t scientists trust atoms? Because they make up everything.', 'Unknown', 5),
('I''m not arguing, I''m just explaining why I''m right.', 'Unknown', 5),
('Common sense is like deodorant. The people who need it most never use it.', 'Unknown', 5),
('My bed is a magical place where I suddenly remember everything I forgot to do.', 'Unknown', 5),
('I always arrive late at the office, but I make up for it by leaving early.', 'Charles Lamb', 5),
('The elevator to success is out of order. You''ll have to use the stairs, one step at a time.', 'Joe Girard', 5),
('I''m not great at the advice. Can I interest you in a sarcastic comment?', 'Chandler Bing', 5),
('Age is an issue of mind over matter. If you don''t mind, it doesn''t matter.', 'Mark Twain', 5),
('By working faithfully eight hours a day you may eventually get to be boss and work twelve hours a day.', 'Robert Frost', 5),
('The road to success is dotted with many tempting parking spaces.', 'Will Rogers', 5),
('Everything is funny, as long as it''s happening to somebody else.', 'Will Rogers', 5),
('Inside me there''s a thin person struggling to get out, but I can usually sedate him with four or five cupcakes.', 'Bob Thaves', 5);

-- ============================================
-- Additional Mixed Quotes
-- ============================================
INSERT INTO quotes (text, author, category_id) VALUES
('The only person you are destined to become is the person you decide to be.', 'Ralph Waldo Emerson', 1),
('Strive not to be a success, but rather to be of value.', 'Albert Einstein', 3),
('Two roads diverged in a wood, and I—I took the one less traveled by, And that has made all the difference.', 'Robert Frost', 4),
('I attribute my success to this: I never gave or took any excuse.', 'Florence Nightingale', 3),
('You miss 100% of the shots you don''t take.', 'Wayne Gretzky', 1),
('Whether you think you can or you think you can''t, you''re right.', 'Henry Ford', 1),
('The mind is not a vessel to be filled, but a fire to be kindled.', 'Plutarch', 4),
('Love all, trust a few, do wrong to none.', 'William Shakespeare', 2),
('The best revenge is massive success.', 'Frank Sinatra', 3),
('If you want to lift yourself up, lift up someone else.', 'Booker T. Washington', 4);

-- ============================================
-- Set initial Quote of the Day
-- ============================================
INSERT INTO quote_of_the_day (quote_id, date)
SELECT id, CURRENT_DATE
FROM quotes
WHERE is_active = TRUE
ORDER BY RANDOM()
LIMIT 1
ON CONFLICT (date) DO NOTHING;

-- ============================================
-- COMPLETION MESSAGE
-- ============================================
DO $$
DECLARE
    quote_count INTEGER;
BEGIN
    SELECT COUNT(*) INTO quote_count FROM quotes;
    RAISE NOTICE '✅ Successfully seeded % quotes!', quote_count;
    RAISE NOTICE '📚 Categories: Motivation, Love, Success, Wisdom, Humor';
    RAISE NOTICE '🎯 Quote of the Day has been set';
    RAISE NOTICE '🚀 Your database is ready to use!';
END $$;
