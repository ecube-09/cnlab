set ns [new Simulator]
set nam [open lab1.nam w]
set trace [open lab1.tr w]
$ns namtrace-all $nam
$ns trace-all $trace

proc finish {} {
    global ns nam trace
    $ns flush-trace
    close $nam
    close $trace
    exec nam lab1.nam &
    exit 0
}

set n0 [$ns node]
set n1 [$ns node]
set n2 [$ns node]

$ns duplex-link $n0 $n1 1Mb 10ms DropTail
$ns duplex-link $n1 $n2 512Kb 10ms DropTail
$ns queue-limit $n1 $n2 10

set udp [new Agent/UDP]
set sink [new Agent/Null]
$ns attach-agent $n0 $udp
$ns attach-agent $n2 $sink
$ns connect $udp $sink

set cbr [new Application/Traffic/CBR]
$cbr set packetSize_ 500
$cbr set interval_ 0.005
$cbr attach-agent $udp

$ns at 0.2 "$cbr start"
$ns at 4.5 "$cbr stop"
$ns at 5.0 "finish"
$ns run
