BEGIN { dropped = 0 }
$1 == "d" {
    dropped++
    printf("%s\t%s\n", $5, $11)
}
END { printf("Packets dropped: %d\n", dropped) }
