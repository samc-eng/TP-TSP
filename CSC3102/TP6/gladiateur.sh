#! /bin/bash

if [ $# -ne 1 ]; then #verif nombre d'arguments
		echo "Usage: $0 N"
		exit 1
fi

trap 'echo $$: Morituri te salutant; exit 0' USR1
trap './cesar.sh' INT
trap './cesar.sh' TERM

if [ -z "$pidInitial" ]; then
		export pidInitial
		pidInitial=$$
fi

echo "Processus $$ démarre avec le processus initial $pidInitial"
echo $$>>arene.txt

if [ "$1" -gt 1 ]; then
		K=$(expr "$1" - 1)
		echo "  Il reste $K processus à créer"
		$0 $K &   # $0 est le nom du script, ça permet de ne plus dépendre de ce nom
else
		echo "  Fin de chaîne"
fi

while true; do
    echo "$$: Ave César"
    sleep 5 &
    wait $!
done

exit 0
