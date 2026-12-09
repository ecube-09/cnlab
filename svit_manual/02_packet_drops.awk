BEGIN { dropped = 0 }
$1 == "d" { dropped++ }
END { printf("Packets dropped: %d\n", dropped) }
