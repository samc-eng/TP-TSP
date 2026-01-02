#! /bin/bash

if [[ $# -ne 1 || -d chemin ]]; then
    echo "Erreur : il faut un argument et que ce ne soit pas un chemin vers un répertoire existant" >&2
    exit 1
fi

exec 3>$1
while read line; do
    echo "$line" >&1
    echo "$line" >&3
done <&0

exit 0
