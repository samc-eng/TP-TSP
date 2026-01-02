#! /bin/bash

echo 5 > semaphore_counter_paniers
echo 3 > semaphore_counter_cabines

touch semaphore_waiting_queue_cabines
touch semaphore_waiting_queue_paniers

nb=5
for x in $(seq 1 $nb); do
    echo 0 > panier$x
done

nb=3
for x in $(seq 1 $nb); do
    echo 0 > cabine$x
done

nb=10
for x in $(seq 1 $nb); do
    ./usager.sh &
done

wait

echo Processus lancement se termine
exit 0
