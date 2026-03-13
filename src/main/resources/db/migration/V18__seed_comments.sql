INSERT INTO comments (content, post_id, likes) VALUES
                                                   ('Obsidian is basically nature''s knife. Respect.', (SELECT id FROM posts WHERE content LIKE '%obsidian%' LIMIT 1), 0),
('I mean, have you seen a geode? Earth is showing off again.', (SELECT id FROM posts WHERE content LIKE '%obsidian%' LIMIT 1), 0),
('Granite countertops are peak geological flex.', (SELECT id FROM posts WHERE content LIKE '%granite%' LIMIT 1), 0),
('My kitchen worktop just became 10x more interesting.', (SELECT id FROM posts WHERE content LIKE '%granite%' LIMIT 1), 0),
('Rock identification is a perfectly valid lunch activity.', (SELECT id FROM posts WHERE content LIKE '%lunch break%' LIMIT 1), 0),
('No ragrets is right. Geology never disappoints.', (SELECT id FROM posts WHERE content LIKE '%lunch break%' LIMIT 1), 0),
('Limestone really does hold everything together. Respect.', (SELECT id FROM posts WHERE content LIKE '%limestone%' LIMIT 1), 0),
('Basically the unsung hero of the mineral world.', (SELECT id FROM posts WHERE content LIKE '%limestone%' LIMIT 1), 0),
('Trilobites were around for 270 million years. Legends.', (SELECT id FROM posts WHERE content LIKE '%trilobite%' LIMIT 1), 0),
('Finding a fossil is basically time travel. Love this.', (SELECT id FROM posts WHERE content LIKE '%trilobite%' LIMIT 1), 0);