INSERT INTO users (username, enabled, name, bio, image_filename) VALUES
                                                                     ('alice.johnson@email.com', true, 'Alice Johnson', 'Coffee lover.', 'placeholder.png'),
                                                                     ('bob.smith@email.com', true, 'Bob Smith', 'Avid hiker.', 'placeholder.png'),
                                                                     ('carol.white@email.com', true, 'Carol White', 'Book worm.', 'placeholder.png'),
                                                                     ('david.brown@email.com', true, 'David Brown', 'Tech enthusiast.', 'placeholder.png'),
                                                                     ('emma.davis@email.com', true, 'Emma Davis', 'Amateur chef.', 'placeholder.png'),
                                                                     ('frank.miller@email.com', true, 'Frank Miller', 'Music fan.', 'placeholder.png'),
                                                                     ('grace.wilson@email.com', true, 'Grace Wilson', 'Dog person.', 'placeholder.png'),
                                                                     ('henry.moore@email.com', true, 'Henry Moore', 'Film buff.', 'placeholder.png'),
                                                                     ('isla.taylor@email.com', true, 'Isla Taylor', 'Yoga enthusiast.', 'placeholder.png'),
                                                                     ('jack.anderson@email.com', true, 'Jack Anderson', 'Keen gardener.', 'placeholder.png')
    ON CONFLICT (username) DO NOTHING;