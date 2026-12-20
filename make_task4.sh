#!/bin/bash
# Usage: ./make_task4.sh 260903 > inputs/task4.txt
# Makes the input of Task 4 from a 6-digit barcode: bag = (digit + 1) * 5 liters.
code="$1"
if [[ ! "$code" =~ ^[0-9]{6}$ ]]; then
  echo "Usage: $0 <6-digit barcode>" >&2
  exit 1
fi
echo 6
echo "10 20 20 30 50 80"
for i in 0 1 2 3 4 5; do
  d=${code:$i:1}
  echo "put S$((i + 1)) $(( (d + 1) * 5 ))"
done
echo "take S2"
echo "take S5"
echo "put S7 40"
echo "put S8 15"
echo "report"
