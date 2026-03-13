INSERT INTO likes (post_id, user_id) VALUES
                                         ((SELECT id FROM posts WHERE content LIKE '%obsidian%' LIMIT 1), (SELECT id FROM users WHERE username = 'bob.smith@email.com')),
((SELECT id FROM posts WHERE content LIKE '%obsidian%' LIMIT 1), (SELECT id FROM users WHERE username = 'carol.white@email.com')),
((SELECT id FROM posts WHERE content LIKE '%granite%' LIMIT 1), (SELECT id FROM users WHERE username = 'alice.johnson@email.com')),
((SELECT id FROM posts WHERE content LIKE '%granite%' LIMIT 1), (SELECT id FROM users WHERE username = 'david.brown@email.com')),
((SELECT id FROM posts WHERE content LIKE '%lunch break%' LIMIT 1), (SELECT id FROM users WHERE username = 'emma.davis@email.com')),
((SELECT id FROM posts WHERE content LIKE '%lunch break%' LIMIT 1), (SELECT id FROM users WHERE username = 'frank.miller@email.com')),
((SELECT id FROM posts WHERE content LIKE '%limestone%' LIMIT 1), (SELECT id FROM users WHERE username = 'bob.smith@email.com')),
((SELECT id FROM posts WHERE content LIKE '%limestone%' LIMIT 1), (SELECT id FROM users WHERE username = 'grace.wilson@email.com')),
((SELECT id FROM posts WHERE content LIKE '%trilobite%' LIMIT 1), (SELECT id FROM users WHERE username = 'alice.johnson@email.com')),
((SELECT id FROM posts WHERE content LIKE '%trilobite%' LIMIT 1), (SELECT id FROM users WHERE username = 'carol.white@email.com'))
ON CONFLICT DO NOTHING;