#!/bin/bash
# Compile modules
javac -d mods/com.utils modules/com.utils/module-info.java modules/com.utils/com/utils/Greeter.java
javac --module-path mods -d mods/com.greetings modules/com.greetings/module-info.java modules/com.greetings/com/greetings/Main.java
# Run
java --module-path mods -m com.greetings/com.greetings.Main
