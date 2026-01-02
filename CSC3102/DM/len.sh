#! /bin/bash

cnt=0
arg=$1

if [ $arg -eq 0 ]; then #je considère seulement que 0=00=000=... a une taille de 1, par contre 042 a une taille dde 2
    cnt=1
else
    while [ $arg -gt 0 ]; do
        arg=$(expr $arg / 10)
        cnt=$(expr $cnt + 1)
    done
fi

echo $cnt

exit 0
