#! /bin/bash

if [ $# -ne 1 ]; then
    echo "Erreur : il faut un uique arguement"
    exit 1
fi

x=$$


if [ -z "$pidInitial" ]; then
    echo "Processus initial $x démarre"
    pidInitial=$$
    export pidInitial
else
    echo "Processus $x démarre avec le processus initial $pidInitial"
fi
if [ $1 -gt 1 ]; then
    k=$(expr $1 - 1)
    echo Il reste $k processus à créer
    ./chaines.sh $k
else
    echo Fin de chaine
fi


exit 0
