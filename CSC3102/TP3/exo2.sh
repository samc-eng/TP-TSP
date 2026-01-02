#! /bin/bash

if [[ $# -ne 2 || ! -e $1 || -d $1 ]]; then
    echo "Erreur : arguments non valide" >&2
    exit 1
fi

set -f
while read line; do
    if [ -n "$line" ]; then
    num=0
        for word in $line; do
            num=$(expr $num + 1)
            if [ $num -eq $2 ];then
                echo "$word" >&2
            fi
        done
    fi
done <$1

exit 0
