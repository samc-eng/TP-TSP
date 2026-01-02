#!/bin/bash

if ! [ -e $1/friends ]; then
    echo "nok user "$1" does not exist"
    exit 1
fi

sender=$1
receiver=$2
./P.sh $receiver.lock
if ! [ -e $2/friends ]; then
    echo "nok user "$2" does not exist"
    exit 1
    ./V.sh $receiver.lock
fi

if ! grep "^$2$" "$1"/friends > /dev/null; then
    echo "nok user "$1" is not a friend of '$2'"
    exit 1
    ./V.sh $receiver.lock
fi

shift 2
echo $sender : $@ >> $receiver/wall
./V.sh $receiver.lock

echo "ok"
exit 0
