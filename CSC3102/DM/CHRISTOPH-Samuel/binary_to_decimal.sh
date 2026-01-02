#! /bin/bash

arg=$1
reste=0
puissance=1 #utilisation de la puissance pour créer le décalage

while [ $arg -gt 0 ]; do
    bit=$(expr $arg % 10)
    if [ $bit -gt 1 ]; then #si les chiffres sont supérieurs à 1 c'est pas binaire!
        ./readme.sh
        exit
    else
        reste=$(expr $reste + $(expr $bit \* $puissance))
        puissance=$(expr $puissance \* 2)
        arg=$(expr $arg / 10)
    fi
done

echo $reste
exit 0
