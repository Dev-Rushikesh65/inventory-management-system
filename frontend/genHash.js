const bcrypt = require('bcryptjs');

const saltRounds = 10;
const password = "admin123";

bcrypt.hash(password, saltRounds, function(err, hash) {
    if (err) {
        console.error(err);
        return;
    }
    console.log("HASH:", hash);
});
