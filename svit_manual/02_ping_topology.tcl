set ns [new Simulator]
set nam [open lab2.nam w]
set trace [open lab2.tr w]
$ns namtrace-all $nam
$ns trace-all $trace

proc finish {} {
    global ns nam trace
    $ns flush-trace
    close $nam
    close $trace
    exec nam lab2.nam &
    exit 0
}

for {set i 0} {$i <= 6} {incr i} {
    set n($i) [$ns node]
}

Agent/Ping instproc recv {from rtt} {
    $self instvar node_
    puts "node [$node_ id] received ping from $from in $rtt ms"
}

for {set i 1} {$i <= 6} {incr i} {
    $ns duplex-link $n($i) $n(0) 1Mb 10ms DropTail
    set ping($i) [new Agent/Ping]
    $ns attach-agent $n($i) $ping($i)
}

$ns queue-limit $n(0) $n(4) 3
$ns queue-limit $n(0) $n(5) 2
$ns queue-limit $n(0) $n(6) 2

$ns connect $ping(1) $ping(4)
$ns connect $ping(2) $ping(5)
$ns connect $ping(3) $ping(6)

for {set i 1} {$i <= 6} {incr i} {
    $ns at [expr {0.2 * $i}] "$ping($i) send"
}
$ns at 2.0 "finish"
$ns run
