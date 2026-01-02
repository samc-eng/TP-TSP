#! /bin/bash

if [ $# -lt 2 ] ; then
  echo "Il faut au moins deux parametres"
  exit 1
fi

if [ -d "$1" ] ; then
  echo "Le premier parametre ne doit pas etre un repertoire"
  exit 1
fi

fichier=$1
shift

for i in "$@" ; do
  ./P.sh $fichier.lock
  echo "ajout : test l'existence de $i"
  if [ ! -f "$i" ] ; then
    # dort une seconde pour voir l'exécution suggérée en question b
    sleep 1

    echo "ajout : crée le fichier $i"
    touch "$i"

    # décommentez cette ligne pour voir l'exécution suggérée en question e
    #sleep 2

    echo "ajout : ajoute $i à $fichier"
    echo "$i" >> "$fichier"
   fi
   ./V.sh $fichier.lock
done
