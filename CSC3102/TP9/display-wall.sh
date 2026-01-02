#!/bin/bash

./P.sh $1.lock
if ! [ -e $1/friends ]; then
    echo "nok user "$1" does not exist"
    exit 1
    ./V.sh $1.lock
fi

echo start-of-file
cat $1/wall
echo end-of-file
./V.sh $1.lock

exit 0
