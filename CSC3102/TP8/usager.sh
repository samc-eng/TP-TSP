#! /bin/bash

#correction sans interblocage: panier puis cabine
echo $$ utilise panier
./acquireresource.sh panier

echo $$ arrive et utilise cabine
./acquireresource.sh cabine

echo $$ libère cabine avant baignade
./releaseresource.sh cabine


echo $$ se baigne
sleep 5
echo $$ a finit de se baigner


echo $$ utilise cabine après baignade
./acquireresource.sh cabine

echo $$ libère panier
./releaseresource.sh panier

echo $$ libère cabine après baignade
./releaseresource.sh cabine

echo $$ quitte la piscine

exit 0
