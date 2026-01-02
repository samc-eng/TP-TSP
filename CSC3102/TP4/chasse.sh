#! /bin/bash


base=CarnetsDeVoyage
cur=0

for x in $base/19[7-9][0-9][-_][[:upper:]]*/; do
	if [ $(du -d0 $x | cut -f1) -ge $cur ]; then
		cur=$(du -d0 $x | cut -f1)
		rep=$x
	fi
done


for x in $(find $rep -name "*Itineraire*" -type f); do
	if grep -q "Bilbon" $x; then
		y=$(grep ".*à.*" $x | sort | head -n3 | cut -c1 | tr -d "\n")
		if [ "$y" = "CEL" ]; then
			cle="$x"
		fi
	fi
done

echo $cle
sort -k 3,3 $cle | grep . > Itineraire_trie.txt
head -n2 Itineraire_trie.txt > Itineraire_trie_compact.txt
tail -n2 Itineraire_trie.txt > Itineraire_trie_compact.txt
mots=$(cut -d " " -f 3,3 Itineraire_trie_compact.txt)
rm Itineraire_trie.txt Itineraire_trie_compact.txt

tresor=$base
for x in $mots; do
	tresor="$tresor/$x"
done

echo $tresor
cat $tresor

exit 0
