#!/bin/bash

./P.sh $1.lock
if ! [ -e $1/friends ]; then
    echo "nok user "$1" does not exist"
    exit 1
    ./V.sh $1.lock
fi

if ! [ -e $2/friends ]; then
    echo "nok user "$2" does not exist"
    exit 1
    ./V.sh $1.lock
fi

if grep "^$2$" $1/friends > /dev/null;then
    echo "nok user "$2" is already a friend of "$1""
    exit 1
    ./V.sh $1.lock
fi

echo $2>>$1/friends
./V.sh $1.lock

echo "ok"

exit 0
