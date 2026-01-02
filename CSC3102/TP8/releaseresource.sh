#! /bin/bash

if [ $# -eq 0 ]; then
    echo "Il faut au moins entrer un argument du type cabine ou panier"
    exit 1
fi

for x in cabine* panier*; do
    read var_x < $x
    if [ $var_x -eq $PPID ]; then
        echo 0 > $x
        break
    fi
done

./P.sh semaphore_counter_${1}s.lock
read var<semaphore_counter_${1}s
var=$(expr $var + 1)
echo $var>semaphore_counter_${1}s
./V.sh semaphore_counter_${1}s.lock

exit 0
