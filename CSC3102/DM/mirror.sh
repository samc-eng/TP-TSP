#! /bin/bash

arg=$1
reste="" #on transforme en chaine de caractères pour garder les 0

if [ $arg -eq 0 ]; then
    reste="0"
fi

while [ $arg -gt 0 ]; do
    chiffre=$(expr $arg % 10)
    reste="$reste$chiffre"
    arg=$(expr $arg / 10)
done

echo "$reste"

exit 0
