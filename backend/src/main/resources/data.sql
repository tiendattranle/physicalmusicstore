INSERT INTO users (username, hash_password, first_name, last_name, role)
VALUES
    ('admin', '$2a$10$/jJk08DS2KDkZoeuKyL1WeoFuUpjBwxL3bsMwIo8x3mar4bVyKkdu', 'admin', '', 'ADMIN')
ON CONFLICT (username) DO NOTHING
;

INSERT INTO carts (user_id)
VALUES
    (1)
ON CONFLICT (user_id) DO NOTHING
;

INSERT INTO categories (name) 
VALUES
    ('CDs'),
    ('Vinyls'),
    ('Cassettes'),
    ('Digital Download'),
    ('Merchandise');

INSERT INTO products (name, price, stock, category_id, image_url, description)
VALUES
    ('The Vent Sessions 7"', 
    390000, 
    1000,
    2,
    'the-vent-sessions-7-inch.webp',
    'Limited edition 7" pressing of Watch It Burn and bandaids pressed onto store exclusive color vinyl.

Tracklist:
Side A: bandaids
Side B: Watch It Burn'),
    
    ('Woman’s World CD Single', 
    80000, 
    500,
    1,
    'womans-world-cd-single.webp',
    'A limited edition CD single of the brand new song, Woman’s World.

Track 1: Woman’s World
Track 2: Woman’s World (Instrumental)'),
    
    ('143 Exclusive Deluxe Purple Vinyl', 
    1000000, 
    20,
    2,
    '143-exclusive-deluxe-purple-vinyl.webp',
    '143 IS A PARTY AND EVERYONE IS INVITED!

Katy Perry has officially launched an exciting new era with the long awaited sixth studio album 143.

Katy set out to create a bold, exuberant, celebratory dance-pop album with the symbolic 143 numerical expression of love as a throughline message.

The result is a sexy, fearless, return to form for the multifaceted musician with an album jam packed with the empowering, sexy, & provocative pop anthems you’ve come to love. This is an album with a lot of heart and a lot of BPM.

Get ready to pop off!

Katy Perry Store Exclusive Vinyl:
Limited Edition Gatefold
Sparkle Embossing
Purple Vinyl
Bonus Track'),
    
    ('143 - Katy Party Pack', 
    780000, 
    20,
    1,
    '143-katy-party-pack.webp',
    '143 IS A PARTY AND EVERYONE IS INVITED!

Katy Perry has officially launched an exciting new era with the long awaited sixth studio album 143. Katy set out to create a bold, exuberant, celebratory dance-pop album with the symbolic 143 numerical expression of love as a through line message. The result is a sexy, fearless, return to form for the multifaceted musician with an album jam packed with the empowering, sexy, & provocative pop anthems you''ve come to love. This is an album with a lot of heart and a lot of BPM.

Get ready to pop off!

 
Fan Box Includes:
 
Exclusive ''Tuck in Flap'' Wallet
CD in wallet
20pg Booklet
2x Art Cards
1x Bookmark
1x Poster
2x Lyric Cards
4x Exclusive Collectible Photocards'),
    
    ('Witness 2LP', 
    860000, 
    50,
    2,
    'witness-2lp.webp',
    'Tracklist:

Side A
1. Witness
2. Hey Hey Hey
3. Roulette
4. Swish Swish

Side B
1. Déjà Vu
2. Power
3. Mind Maze
4. Miss You More

Side C    
1. Chained to the Rhythm
2. Tsunami
3. Bon Appétit
4. Bigger Than Me

Side D
1. Save As Draft
2. Pendulum
3. Into Me You See'),
    
    ('Smile Cassette', 
    440000, 
    15,
    3,
    'smile-cassette.webp',
    'Tracklist:

1. Never Really Over
2. Cry About It Later
3. Teary Eyes
4. Daisies 
5. Resilient
6. Not The End of the World
7. Smile
8. Champagne Problems
9. Tucked
10. Harleys in Hawaii
11. Only Love
12. What Makes A Woman'),
    
    ('Smile Picture Disc (Alternate Cover #1)', 
    860000, 
    10,
    2,
    'smile-picture-disc-alternate-cover-1.webp',
    'Tracklist:

Side A
1. Never Really Over
2. Cry About It Later
3. Teary Eyes
4. Daisies 
5. Resilient
6. Not The End of the World

Side B
1. Smile
2. Champagne Problems
3. Tucked
4. Harleys in Hawaii
5. Only Love
6. What Makes A Woman'),
    
    ('143 Spotify Fans First Exclusive Clear Orange Vinyl', 
    860000, 
    15,
    2,
    '143-spotify-fans-first-exclusive-clear-orange-vinyl.webp',
    '#Spotifyfansfirst 

143 IS A PARTY AND EVERYONE IS INVITED!

Katy Perry has officially launched an exciting new era with the long awaited sixth studio album 143. 

Katy set out to create a bold, exuberant, celebratory dance-pop album with the symbolic 143 numerical expression of love as a throughline message.

The result is a sexy, fearless, return to form for the multifaceted musician with an album jam packed with the empowering, sexy, & provocative pop anthems you''ve come to love. This is an album with a lot of heart and a lot of BPM.

Get ready to pop off!

Spotify Fans First Exclusive Vinyl:
Exclusive Cover Art
Limited Edition Transparent Orange Vinyl'),
    
    ('PRISM - Exclusive 10th Anniversary Edition Vinyl', 
    980000, 
    10,
    2,
    'prism-exclusive-10th-anniversary-edition-vinyl.webp',
    'PRISM 10th Anniversary Edition

· The original album on “prismatic splatter” vinyl + 3 bonus tracks
· Packaging features rainbow holofoil lettering
· 12 page Deluxe Photobook featuring the original album shoot + previously unseen imagery

Tracklist:

A1: Roar
A2: Legendary Lovers
A3: Birthday
A4: Walking On Air

B1: Unconditionally
B2: Dark Horse (feat. Juicy J)
B3: This Is How We Do
B4: International Smile

C1: Ghost
C2: Love Me
C3: This Moment
C4: Double Rainbow

D1: By the Grace Of God
D2: Spiritual
D3: It Takes Two
D4: Choose Your Battles

Please note that each vinyl is unique and the colors may appear slightly different from the image displayed.'),
    
    ('Teenage Dream - Exclusive Teenager Edition Vinyl', 
    980000, 
    20,
    2,
    'teenage-dream-exclusive-teenager-edition-vinyl.webp',
    'The original album on red/white peppermint pinwheel vinyl with bonus Complete Confection tracks
· Packaging features matte and gloss varnishes + additional photography
· 24 inch poster featuring previously unseen imagery from the original album shoot

Tracklist:

A1: Teenage Dream
A2: Last Friday Night
A3: California Gurls feat. Snoop Dogg
A4: Firework
A5: Peacock

B1: Circle The Drain
B2: The One That Got Away
B3: E.T
B4: Who Am I Living For?
B5: Pearl

C1: Hummingbird Heartbeat
C2: Not Like the Movies
C3: The One That Got Away (Acoustic)
C4: Part Of Me
C5: Wide Awake

D1: Dressin’ Up
D2: E.T (feat. Kanye West)
D3: Last Friday Night (T.G.I.F) (feat. Missy Elliott)
D4: Tommie Sunshine’s Megasix Smash-Up

Please note that each vinyl is unique and the colors may appear slightly different from the image displayed.'),
    
    ('Smile Standard Vinyl', 
    860000, 
    14,
    2,
    'smile-standard-vinyl.webp',
    'Tracklist

1. Never Really Over
2. Cry About It Later
3. Teary Eyes
4. Daisies 
5. Resilient
6. Not The End of the World
7. Smile
8. Champagne Problems
9. Tucked
10. Harleys in Hawaii
11. Only Love
12. What Makes A Woman'),
    
    ('One Of The Boys - Exclusive 15th Year Anniversary Edition Vinyl', 
    860000, 
    16,
    2,
    'one-of-the-boys-exclusive-15th-year-anniversary-edition-vinyl.webp',
    'One Of The Boys 15th Year Anniversary Edition

· The original album on cloudy blue sky vinyl housed in an embossed jacket
· Bonus 7” of ‘A Cup of Coffee and ‘I Think I’m Ready’ on opaque violet vinyl with new cover art
· 2024 Calendar featuring the original album shoot + previously unseen imagery.

Tracklist:

A1: One Of The Boys
A2: I Kissed A Girl
A3: Waking Up In Vegas
A4: Thinking Of You
A5: Mannequin
A6: Ur So Gay

B1: Hot N Cold
B2: If You Can Afford Me
B3: Lost
B4: Self Inflicted
B5: I’m Still Breathing
B6: Fingerprints

Bonus 7"
K1: A Cup of Coffee
P1: I Think I''m Ready

Please note that each vinyl is unique and the colors may appear slightly different from the image displayed.'),
    
    ('Katy CATalog Collector’s Edition Boxset', 
    2600000, 
    0,
    2,
    'katy-catalog-collectors-edition-boxset.webp',
    'Final limited edition boxsets

2024 marks a momentous year in the iconic career of Katy Perry.

One Of The Boys, Katy’s remarkable breakthrough album and the home of groundbreaking anthems "I Kissed A Girl" and "Hot N Cold", celebrates its 15 Year Anniversary.

Teenage Dream, widely considered by many to be one of the greatest Pop albums of all time and the first album in history by a female artist to feature 5 #1 singles, finally becomes a "Teenager".

And Prism, which includes the chart topping superhits "Dark Horse" and "Roar", celebrates its 10th Birthday.

To commemorate these monumental anniversaries, Katy is releasing the ‘Katy Perry CATalog Collector’s Edition Boxset’

This exquisitely presented limited edition boxset is individually numbered and features new and exclusive editions of each of these seminal albums, including:

One Of The Boys 15th Year Anniversary Edition

· The original album on cloudy blue sky vinyl housed in an embossed jacket
· Bonus 7” of ‘A Cup of Coffee and ‘I Think I’m Ready’ on opaque violet vinyl with new cover art
· 2024 Calendar featuring the original album shoot + previously unseen imagery.

Teenage Dream ‘Teenager Edition’

· The original album on red/white peppermint “pinwheel” vinyl with bonus Complete Confection tracks
· Packaging features matte and gloss varnishes + additional photography
· 24” poster featuring previously unseen imagery from the original album shoot

Prism 10th Anniversary Edition

· The original album on “prismatic splatter” vinyl + 3 bonus tracks
· Packaging features rainbow holofoil lettering
· 12 page Deluxe Photobook featuring the original album shoot + previously unseen imagery'),
    
    ('The Life of a Showgirl: Sweat and Vanilla Perfume Portofino Orange Glitter Vinyl', 
    780000, 
    120,
    2,
    'the-life-of-a-showgirl-sweat-and-vanilla-perfume-portofino-orange-glitter-vinyl.webp',
    '12 Tracks
PORTOFINO ORANGE GLITTER VINYL (translucent orange vinyl with gold glitter)
Collectible double gatefold jacket with unique front and back cover.
Full size gatefold photograph of Taylor.
Double-sided foldout panel attached to gatefold which includes a unique poem written by Taylor on one side and a photo strip with 4 unique photos on the other side.
Collectible album sleeves which include never-before-seen photos and album lyrics.
Limit 4 per customer. U.S. Customers Only.

This product is only available to customers using both a U.S. billing and shipping address for their order.

Depiction of this product is a digital rendering and for illustrative purposes only. Actual product detailing may vary.

Please note due to the custom manufacture process, each vinyl unit may be slightly different in coloration.

© 2025 Taylor Swift
Taylor Swift®
Used By Permission. All Rights Reserved.'),
    
    ('The Tortured Poets Department CD + Bonus Track "The Manuscript"', 
    340000, 
    1000,
    1,
    'the-tortured-poets-department-cd-bonus-track-the-manuscript.webp',
    'The Tortured Poets Department CD + Bonus Track “The Manuscript”

16 Tracks + Bonus Track “The Manuscript”
Collectible CD album in single jewel case with unique front and back cover art
1 Disc album with collectible disc artwork
A collectible 20-page booklet that includes all song lyrics and unique photos
10”x10” Double-Sided Poster
Side 1 includes full size photograph of Taylor Swift
Side 2 includes a replica of Taylor Swift''s handwritten lyrics unique to this CD

Limit 4 per customer. U.S. Customers Only.

This product is only available to customers using both a U.S. billing and shipping address for their order.

Depiction of this product is a digital rendering and for illustrative purposes only. Actual product detailing may vary.

© 2024 Taylor Swift
Taylor Swift®
Used By Permission. All Rights Reserved.'),
    
    ('Midnights: Moonstone Blue Edition Vinyl', 
    780000, 
    200,
    2,
    'midnights-moonstone-blue-edition-vinyl.webp',
    'Each Vinyl Album Includes:
13 Songs
1 of 4 collectible album jackets with unique front and back cover art
1 of 4 unique marbled color vinyl discs (the Moonstone Blue Edition features a moonstone blue marbled color disc)
1 of 4 collectible album sleeves (each side features a different
full-size photo of Taylor)
1 of 4 full-size gatefold photos
A collectible 8-page lyric booklet with never-before-seen photos, unique to Midnights variants

Limit 4 per customer. U.S. Customers Only.
This product is only available to customers using both a U.S. billing and shipping address for their order.

Depiction of this product is a digital rendering and for illustrative purposes only. Actual product detailing may vary. Please note due to the custom marbling process, each vinyl unit will be slightly different in coloration.

© 2022 Taylor Swift
Taylor Swift®
Used By Permission. All Rights Reserved.'),
    
    ('the "in the trees" edition deluxe cd', 
    340000, 
    2500,
    1,
    'folklore-the-in-the-trees-edition-deluxe-cd.webp',
    'Each deluxe cd album includes:
16 songs + bonus song "the lakes"
1 of 8 unique, collectible covers
1 of 8 unique, collectible back covers
1 of 8 unique disc photos
1 of 8 collectible album lyric booklets (each version contains 5 unique photos and artwork)

Limit 4 per customer.

© 2020 Taylor Swift
Taylor Swift®
Used By Permission. All Rights Reserved. '),
    
    ('Speak Now (Taylor''s Version) 3LP Orchid Marbled Vinyl', 
    1100000, 
    2400,
    2,
    'speak-now-(taylors-version)-3lp-orchid-marbled-vinyl.webp',
    'Ships on or about September 21, 2026

Each Vinyl Album Includes:
22 Songs
Including 6 previously unreleased Songs From The Vault
Collectible album jacket with unique front and back cover art
3 unique Orchid marbled color vinyl discs
Collectible album sleeves including lyrics and never-before-seen photos
Full size gatefold photograph and prologue
Limit 4 per customer. U.S. Customers Only.

This product is only available to customers using both a U.S. billing and shipping address for their order.

Depiction of this product is a digital rendering and for illustrative purposes only. Actual product detailing may vary. Please note due to the custom marbling process, each vinyl unit will be slightly different in coloration.

© 2023 Taylor Swift
Taylor Swift®
Used By Permission. All Rights Reserved.'),
    
    ('Smile Lenticular Fan Edition CD', 
    420000, 
    150,
    1,
    'smile-lenticular-fan-edition-cd.webp',
    'Smile Fan Edition CD comes with a lenticular cover.

Tracklist:

1. Never Really Over
2. Cry About It Later
3. Teary Eyes
4. Daisies 
5. Resilient
6. Not The End of the World
7. Smile
8. Champagne Problems
9. Tucked
10. Harleys in Hawaii
11. Only Love
12. What Makes A Woman
13. Small Talk
14. Never Worn White
15. Daisies (Acoustic)
16. Daisies (Oliver Heldens Remix)'),
    
    ('DAISIES 7"', 
    260000, 
    0,
    2,
    'daisies-7-inch.webp',
    'Tracklist:

Side A – Daisies 
Side B – Daises (Instrumental)')
;