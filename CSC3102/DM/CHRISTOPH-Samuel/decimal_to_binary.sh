#! /bin/bash

arg=$1
lst=""

if [ $arg -eq 0 ]; then
    lst="0"
else
    while [ $arg -gt 0 ]; do
        bit=$(expr $arg % 2)
        lst="$bit$lst" #on retourne la division euclidienne grace à la technique des chaines de carctère
        arg=$(expr $arg / 2)
    done
fi

echo "$lst"
exit 0

