set ns [new Simulator] ;# Letter S is capital
set nam [open lab1.nam w] ;# Open a NAM trace file in write mode.
set trace [open lab1.tr w] ;# Keep the packet trace filename.
$ns namtrace-all $nam ;# Keep the NAM filename.
$ns trace-all $trace

proc finish {} {
    global ns nam trace
    $ns flush-trace ;# Clear buffered trace data.
    close $nam
    close $trace
    exec nam lab1.nam &
    exit 0
}

set n0 [$ns node] ;# Create three nodes.
set n2 [$ns node]
set n3 [$ns node]
$ns duplex-link $n0 $n2 200Mb 10ms DropTail ;# Establish the links.
$ns duplex-link $n2 $n3 1Mb 1000ms DropTail
$ns queue-limit $n0 $n2 10

set udp [new Agent/UDP] ;# Attach the transport-layer protocol.
$ns attach-agent $n0 $udp
set cbr [new Application/Traffic/CBR] ;# Attach application-layer traffic.
$cbr set packetSize_ 500
$cbr set interval_ 0.005
$cbr attach-agent $udp

set sink [new Agent/Null] ;# Create the destination sink.
$ns attach-agent $n3 $sink
$ns connect $udp $sink
$ns at 0.1 "$cbr start"
$ns at 1.0 "finish"
$ns run
