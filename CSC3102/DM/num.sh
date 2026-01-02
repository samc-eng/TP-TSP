#! /bin/bash

if [ $# -lt 2 ]; then
    ./readme.sh
else
    op="$1"
        case $op in
            len) op="l";;
            mir) op="m";;
            sum) op="s";;
            bin) op="b";;
            dec) op="d";;
            int) op="i";;
        esac
        shift
        args=$@
        while [ $# -ne 0 ]; do
            arg=$1 #boucle while qui nécessite un shift pour faire changer l'argument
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

exit 0


