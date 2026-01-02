#! /bin/bash

rm -f fic1
rm -f index
touch index

./ajout.sh index fic1 &
./enleve.sh index fic1 &

wait
