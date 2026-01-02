#! /bin/bash

sum=0
arg=$1
while [ $arg -gt 0 ]; do
    sum=$(expr $sum + $(expr $arg % 10)) #somme classique qui s'additionne à la précédente
    arg=$(expr $arg / 10)
done

echo $sum
exit 0
