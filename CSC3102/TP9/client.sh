#!/bin/bash -x

if [ $# -ne 1 ]; then
    echo "il faut un argument ID"
    exit 1
fi

trap 'rm $1.pipe; exit 0' SIGINT

mkfifo $1.pipe
exec 4<>$1.pipe

while true; do
    read req args
    if [ -n $req ]; then
        echo $req $1 $args >mini-facebook.pipe
    fi
done



exit 0
