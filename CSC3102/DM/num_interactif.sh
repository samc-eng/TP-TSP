#! /bin/bash

if [ $# -lt 2 ]; then
    ./readme.sh
else
    op="$1"
        case $op in #on convertie pour avoir qu'à traiter les lettres plus bas
            len) op="l";;
            mir) op="m";;
            sum) op="s";;
            bin) op="b";;
            dec) op="d";;
            int) op="i";;
        esac
        shift
        args=$@

        if [ "$op" = "i" ]; then #mode interactif
            while true; do #on fait une boucle infinie, on en sort seulement si c sélectionné
                echo "Saisissez une opération parmi l, m, s, b, d ; ou c pour quitter."
                read choice #on questionne l'utilisateur
                if [ "$choice" = "c" ]; then
                    echo "Fin du mode interactif"
                    break #on sort de la boucle
                else
                    for arg in $args; do #boucle qui agit sur les arguments
                        isnum="$(expr 0 + "$arg" 2>/dev/null)"
                        if [ -z "$isnum" ]; then
                            ./readme.sh
                            break
                        else
                            case $choice in
                                    l) ./len.sh $arg;;
                                    m) ./mirror.sh $arg;;
                                    s) ./sum_digit.sh $arg;;
                                    d) ./binary_to_decimal.sh $arg;;
                                    b) ./decimal_to_binary.sh $arg;;
                                    *) ./readme.sh
                                        break;;
                        esac
                        fi
                    done
                fi
            done

        else #mode normal
            while [ $# -ne 0 ]; do
                arg=$1
                isnum="$(expr 0 + "$arg" 2>/dev/null)"
                if [ -z "$isnum" ]; then
                    ./readme.sh
                    break
                else
                    if [ "$arg" -lt 0 ]; then
                        ./readme.sh
                        break
                    else
                        case $op in
                            l) ./len.sh $arg;;
                            m) ./mirror.sh $arg;;
                            s) ./sum_digit.sh $arg;;
                            d) ./binary_to_decimal.sh $arg;;
                            b) ./decimal_to_binary.sh $arg;;
                            *) ./readme.sh
                                break;;
                        esac
                    fi
                fi
                shift
            done
        fi
    fi

exit 0
