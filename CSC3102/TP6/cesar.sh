#! /bin/bash

if [ -z "arene.txt" ]; then
    echo "Arene.txt n'existe pas"
    exit 1
fi

while read line; do
    kill -USR1 $line
done < arene.txt
rm arene.txt

exit 0
