BEGIN {
    dropped = 0
    received = 0
}

$1 == "d" { dropped++ }
$1 == "r" { received++ }

END {
    printf("Packets dropped: %d\n", dropped)
    printf("Packets received: %d\n", received)
}
