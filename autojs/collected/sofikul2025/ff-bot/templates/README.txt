Template files the bot looks for.
================================

Create each one with tools/capture.js (screenshot), then crop the
exact image region with your phone's gallery editor and save the
crop into THIS folder with the exact filename below.

  enemy_tag.png   (REQUIRED for reliable combat)
    Crop: an enemy's name tag / health bar area, as seen in-game
    when an enemy is on screen (the red bar above the name tag).
    The bot matches this in the band from 25% to 60% of screen
    height and aims at it. Capture it from a replay or custom
    match so you can get a clean crop.

  death.png       (optional — auto-exit after dying)
    Crop: a distinctive part of the death / spectate screen,
    e.g. the "Spectate" button or the death banner.

  ground.png      (optional — faster landing detection)
    Crop: a distinctive patch of ground texture (not grass-free
    water). If missing, the bot lands 15 seconds after jumping.

  jump.png        (recommended — reliable match-start detection)
    Crop: the "Jump" button as seen during the plane phase. When this
    template exists, the lobby automation stops tapping as soon as the
    button is on screen, so the bot KNOWS the match started instead of
    guessing by time. Also enables automatic retry when matchmaking
    stalls.

Tip: capture screenshots at the same graphics preset you will play
with. Low/Smooth graphics give the cleanest, most stable pixels.