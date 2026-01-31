INSERT INTO feedback_table
(feedback_id, feedback_for, feedback_by, title, message, is_positive, created_at)
VALUES
    ('550e8400-e29b-41d4-a716-446655440001', 'Toybabu Product', 'Customer A', 'Great Quality',
     'The magnetic blocks are made with very strong material and the colors are vibrant. My child has been playing with them for hours every day and the blocks still look brand new. I am really impressed with the overall build quality and safety.',
     true, '2025-01-05 10:30:00'),

    ('550e8400-e29b-41d4-a716-446655440002', 'Toybabu Product', 'Customer B', 'Good but Pricey',
     'The product quality is undoubtedly good and the design is creative. However, I feel the price is slightly higher compared to similar products available in the market. If the price is reduced a bit, it would be perfect.',
     true, '2025-01-06 12:15:00'),

    ('550e8400-e29b-41d4-a716-446655440003', 'Delivery Service', 'Customer C', 'Late Delivery',
     'Although the product itself is good, the delivery took longer than promised. I had to wait several extra days without any proper update. Improving delivery communication would greatly enhance the overall customer experience.',
     false, '2025-01-07 09:45:00'),

    ('550e8400-e29b-41d4-a716-446655440004', 'Customer Support', 'Customer D', 'Helpful Support',
     'I contacted customer support regarding a minor issue and they responded very professionally. They explained everything clearly and resolved my problem quickly. I really appreciate their polite behavior and fast response.',
     true, '2025-01-08 14:20:00'),

    ('550e8400-e29b-41d4-a716-446655440005', 'Toybabu Product', 'Customer E', 'Damaged Box',
     'The product inside was fine, but the outer packaging was slightly damaged when it arrived. While it did not affect the product, better packaging would give a more premium and secure feeling to customers.',
     false, '2025-01-09 16:10:00'),

    ('550e8400-e29b-41d4-a716-446655440006', 'Website', 'Customer F', 'Easy to Use',
     'The website interface is very clean and easy to navigate. Finding products, reading details, and placing an order was smooth and hassle-free. Overall, the website provides a very good user experience.',
     true, '2025-01-10 11:05:00'),

    ('550e8400-e29b-41d4-a716-446655440007', 'Payment System', 'Customer G', 'Payment Issue',
     'I faced an issue during the payment process where the transaction failed but the amount was temporarily deducted. Although the issue was later resolved, the payment system should be made more reliable and stable.',
     false, '2025-01-11 18:40:00'),

    ('550e8400-e29b-41d4-a716-446655440008', 'Toybabu Product', 'Customer H', 'Kids Loved It',
     'My kids absolutely loved the magnetic blocks. They were able to build different structures and stayed engaged for a long time. This toy not only entertains but also helps improve creativity and problem-solving skills.',
     true, '2025-01-12 20:00:00'),

    ('550e8400-e29b-41d4-a716-446655440009', 'Delivery Service', 'user', 'Fast Delivery',
     'I was pleasantly surprised by how fast the delivery was. The product arrived earlier than expected and was well packed. This kind of fast and reliable delivery really builds customer trust.',
     true, '2025-01-13 08:50:00'),

    ('550e8400-e29b-41d4-a716-446655440010', 'Customer Support', 'Customer J', 'No Response',
     'I tried to contact customer support multiple times regarding my issue but did not receive any response. This was disappointing as good support is very important. I hope the response system will be improved in the future.',
     false, '2025-01-14 22:30:00');

INSERT INTO user_table(id, username, password, role)
VALUES (
           'b87622a4-90d8-43b3-a3a6-ea7deafdfacc',
           'faisal',
           '$2a$10$YS0twSnv.HOuXjIw.cX93OnkicP7RyxicLm2lhmtVWTTQLpdjJFtu',
           'ROLE_ADMIN'
       );

INSERT INTO user_table(id, username, password, role)
VALUES (
           '582d85e5-0afe-4c1c-8b3a-f19fc7edfbf6',
           'user',
           '$2a$10$G4BTbomqs51TAQoVF9oRNOgEaclOFTEBjB/55ko.dpc/iO0xw58wa',
           'ROLE_USER'
       );

