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

for {set i 0} {$i < 6} {incr i} {
    set n($i) [$ns node]
}
$ns duplex-link $n(0) $n(4) 1005Mb 1ms DropTail
$ns duplex-link $n(1) $n(4) 50Mb 1ms DropTail
$ns duplex-link $n(2) $n(4) 2000Mb 1ms DropTail
$ns duplex-link $n(3) $n(4) 200Mb 1ms DropTail
$ns duplex-link $n(4) $n(5) 1Mb 1ms DropTail

Agent/Ping instproc recv {from rtt} {
    $self instvar node_
    # Keep a space between $node_ and id in this output.
    puts "node [$node_ id] received answer from $from in $rtt ms"
}

# Agent/Ping is case-sensitive: keep A and P capitalized.
set p1 [new Agent/Ping]
set p2 [new Agent/Ping]
set p3 [new Agent/Ping]
set p4 [new Agent/Ping]
set p5 [new Agent/Ping]
$ns attach-agent $n(0) $p1
$ns attach-agent $n(1) $p2
$ns attach-agent $n(2) $p3
$ns attach-agent $n(3) $p4
$ns attach-agent $n(5) $p5
$p1 set packetSize_ 50000
$p1 set interval_ 0.0001
$p3 set packetSize_ 30000
$p3 set interval_ 0.00001

$ns queue-limit $n(0) $n(4) 5
$ns queue-limit $n(2) $n(4) 3
$ns queue-limit $n(4) $n(5) 2

$ns connect $p1 $p5
$ns connect $p3 $p4
for {set i 1} {$i <= 10} {incr i} {
    set time [expr {$i / 10.0}]
    $ns at $time "$p1 send"
    $ns at $time "$p3 send"
}
$ns at 2.0 "finish"
$ns run
