./gradlew war; cat web/js/app.js | sed 's/--0/-0/g' > tmp.js; mv tmp.js web/js/app.js
