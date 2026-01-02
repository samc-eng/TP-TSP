#! /bin/bash

if [ $# -ne 1 ]; then
    echo "Il faut entrer un argument du type cabine ou panier"
    exit 1
fi



./P.sh semaphore_counter_${1}s.lock
read var<semaphore_counter_${1}s
echo $PPID > semaphore_waiting_queue_${1}s

while [ $var -eq 0 ]; do
    ./V.sh semaphore_counter_${1}s.lock
    sleep 1
    ./P.sh semaphore_counter_${1}s.lock
    read var<semaphore_counter_${1}s

done

grep -v "^$PPID$" "semaphore_waiting_queue_${1}s" > origine.tmp
mv origine.tmp "semaphore_waiting_queue_${1}s"


for x in cabine* panier*; do
    read var_x < $x
    if [ $var_x -eq 0 ]; then
        echo $PPID > $x
        break
    fi
done



var=$(expr $var - 1)
echo $var>semaphore_counter_${1}s
./V.sh semaphore_counter_${1}s.lock


exit 0
