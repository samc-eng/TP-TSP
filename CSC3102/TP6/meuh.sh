#! /bin/bash

if [ $# -ne 1 ]; then #verif nombre d'arguments
		echo "Usage: $0 N"
		exit 1
fi

trap 'echo $$: Morituri te salutant; exit 0' USR1
trap './cesarmeuh.sh' INT
trap './cesarmeuh.sh' TERM

echo $$>>listetube.txt

if [ -z "$pidInitial" ]; then
	pidInitial=$$
	export pidInitial
	succ=tube-$pidInitial-$1
	pred=tube-$$-1
else
	succ=tube-$pidInitial-$1
	M=$(expr $1 + 1)
	pred=tube-$pidInitial-$M
fi

echo "($1)Processus $$ démarre avec le processus initial $pidInitial son succeseur est $succ"


mkfifo $succ

if [ "$1" -gt 1 ]; then
		K=$(expr "$1" - 1)
		echo "Il reste $K processus à créer"
		xterm -reverse -e ./meuh.sh $K &
else
		echo " Fin de chaîne"
		echo Meuh >$succ
fi

exec 3<>$succ


while [ ! -e $pred ]; do
	sleep 1
done

exec 4<>$pred

while true; do
    read var<$pred
    echo $var
    sleep 1
    echo $var>$succ

done

exit 0
