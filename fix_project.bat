@echo off
echo android.useAndroidX=true > C:\androidProject\lastchance\DukeSoundboard\gradle.properties
echo android.enableJetifier=true >> C:\androidProject\lastchance\DukeSoundboard\gradle.properties

cd /d C:\androidProject\lastchance\DukeSoundboard\app\src\main\res\raw
for %%f in (*.mp3) do (
    set "fname=%%f"
    setlocal enabledelayedexpansion
    set "nname=!fname:0=s_0!"
    set "nname=!nname:1=s_1!"
    set "nname=!nname:2=s_2!"
    set "nname=!nname:3=s_3!"
    set "nname=!nname:4=s_4!"
    set "nname=!nname:5=s_5!"
    set "nname=!nname:6=s_6!"
    set "nname=!nname:7=s_7!"
    set "nname=!nname:8=s_8!"
    set "nname=!nname:9=s_9!"
    if not "!fname!"=="!nname!" ren "!fname!" "!nname!"
    endlocal
)

cd /d C:\androidProject\lastchance\DukeSoundboard\app\src\main\res\drawable
ren "Duke-Nukem-3D-Fond-d-ecranP2.jpg" "duke_nukem_bg.jpg"
ren "Duke-Nukem-3D-Fond-d-ecran_1920x1080.jpg" "duke_nukem_bg_large.jpg"
ren "dukeIcon.png" "duke_icon.png"

echo Done.
