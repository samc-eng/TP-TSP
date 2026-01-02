#! /bin/bash

if [ ! -f "listetube.txt" ]; then
    echo "listtube.txt n'existe pas"
    exit 1
fi

while read line; do
    kill -USR1 $line
done < listetube.txt

rm listetube.txt
rm -f tube-$pidInitial*

exit 0
