#! /bin/bash

if [ -z "$1" ] || [ -z "$2" ] || [ -z "$3" ] ; then
  echo "Vous devez saisir un identifiant, un mot de passe et un nom non vide"
  exit 1
fi

./P.sh login.txt.lock
if [ -f login.txt ] && grep "$1" login.txt > /dev/null ; then
  ./V.sh login.txt.lock
  echo "Choisissez un identifiant different de $1"
  exit 1
fi

echo "$1" >> login.txt
./P.sh pass.txt.lock
./V.sh login.txt.lock
echo "$2" >> pass.txt
./P.sh nom.txt.lock
./V.sh pass.txt.lock
echo "$3" >> nom.txt
./V.sh nom.txt.lock

