<?php
$age = 21;
$gender = "female";

if ($gender =="female"){
    if ($age >=18) {
        echo "your gender is: $gender";
        echo "<br> age is: $age";
        echo "<br> you are female debutant!";

    } else {
        echo "your gender is: $gender";
        echo "<br> age is: $age";
        echo "<br> you are not female debutant!";
    }
}

if ($gender =="male"){
    if ($age >=21) {
        echo "your gender is: $gender";
        echo "<br> age is: $age";
        echo "<br> you are male debutant!";

    } else {
        echo "your gender is: $gender";
        echo "<br> age is: $age";
        echo "<br> you are not male debutant!";
    }
}
?>