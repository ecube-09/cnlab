BEGIN { dropped = 0 }
$1 == "d" { dropped++ }
END { printf("Packets dropped due to congestion: %d\n", dropped) }
