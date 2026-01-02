#!/bin/bash

if [ $# -ne 1 ]; then
    echo "nok please provide an identifier"
    exit 1
fi

./P.sh $1.lock
if [ -e $1 ]; then
    echo "nok user "$id" already exists"
    exit 1
    ./V.sh $1.lock
fi

mkdir $1

touch $1/wall
touch $1/friends

./V.sh $1.lock

echo "ok"

exit 0
