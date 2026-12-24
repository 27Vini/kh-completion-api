-- Update the Kingdom Hearts II Final Mix world image paths.
-- Files must be placed in kh-completion-web/public/images/worlds/.
-- The Mysterious Tower has no corresponding image in the supplied set.

UPDATE worlds
SET image_url = CASE name
                    WHEN 'Twilight Town' THEN '/images/worlds/Twilight Town.png'
                    WHEN 'Hollow Bastion / Radiant Garden' THEN '/images/worlds/Hollow Bastion.png'
                    WHEN 'The Land of Dragons' THEN '/images/worlds/The Land of Dragons.png'
                    WHEN 'Beast''s Castle' THEN '/images/worlds/Beast''s Castle.png'
                    WHEN 'Olympus Coliseum' THEN '/images/worlds/Olympus Coliseum.png'
                    WHEN 'Disney Castle' THEN '/images/worlds/Disney Castle.png'
                    WHEN 'Timeless River' THEN '/images/worlds/Timeless River.png'
                    WHEN 'Port Royal' THEN '/images/worlds/Port Royal.png'
                    WHEN 'Agrabah' THEN '/images/worlds/Agrabah.png'
                    WHEN 'Halloween Town' THEN '/images/worlds/Halloween Town.png'
                    WHEN 'Pride Lands' THEN '/images/worlds/Pride Lands.png'
                    WHEN 'Space Paranoids' THEN '/images/worlds/Space Paranoids.png'
                    WHEN 'Atlantica' THEN '/images/worlds/Atlantica.png'
                    WHEN '100 Acre Wood' THEN '/images/worlds/100 Acre Wood.png'
                    WHEN 'The World That Never Was' THEN '/images/worlds/The World That Never Was.png'
                    ELSE image_url
    END
WHERE game = 'KINGDOM_HEARTS_II'
  AND name IN (
               'Twilight Town',
               'Hollow Bastion / Radiant Garden',
               'The Land of Dragons',
               'Beast''s Castle',
               'Olympus Coliseum',
               'Disney Castle',
               'Timeless River',
               'Port Royal',
               'Agrabah',
               'Halloween Town',
               'Pride Lands',
               'Space Paranoids',
               'Atlantica',
               '100 Acre Wood',
               'The World That Never Was'
    );
