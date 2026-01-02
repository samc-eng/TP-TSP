#!/bin/bash -x

trap 'rm mini-facebook.pipe; exit 0' SIGINT

mkfifo mini-facebook.pipe
exec 3<>mini-facebook.pipe

while true; do
    read req id args <mini-facebook.pipe
    if [ "$req" = "create" ]; then
        ./create.sh $id >$id.pipe &
    elif [ "$req" = "add" ]; then
        ./add-friend.sh $id $args >$id.pipe &
    elif [ "$req" = "post" ]; then
        ./post-message.sh $id $args >$id.pipe &
    elif [ "$req" = "display" ]; then
        ./display-wall.sh $id >$id.pipe &
    else
        echo "nok bad request" >$id.pipe &
    fi
done



exit 0
