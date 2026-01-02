#! /bin/bash

if [[ $# -ne 1 || -d chemin ]]; then
    echo "Faux : les arguments sont invalides" >&2
    exit 1
fi

$1
echo 0 > $1

while true; do
    read n < $1
    n=$(expr $n + 1)
    echo $n > $1
    echo $n
    sleep 1
done


exit 0
