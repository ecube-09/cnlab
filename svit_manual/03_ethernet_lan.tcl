set ns [new Simulator]
set nam [open lab3.nam w]
set trace [open lab3.tr w]
$ns namtrace-all $nam
$ns trace-all $trace
$ns color 1 Blue
$ns color 2 Red

proc finish {} {
    global ns nam trace cwnd1 cwnd2
    $ns flush-trace
    close $nam
    close $trace
    close $cwnd1
    close $cwnd2
    exec nam lab3.nam &
    exit 0
}

for {set i 0} {$i <= 8} {incr i} {
    set n($i) [$ns node]
}
$n(7) shape box
$n(7) color Blue
$n(8) shape hexagon
$n(8) color Red

$ns duplex-link $n(1) $n(0) 2Mb 10ms DropTail
$ns duplex-link $n(2) $n(0) 2Mb 10ms DropTail
$ns duplex-link $n(0) $n(3) 1Mb 20ms DropTail
$ns make-lan "$n(3) $n(4) $n(5) $n(6) $n(7) $n(8)" 512Kb 40ms LL Queue/DropTail Mac/802_3
$ns duplex-link-op $n(1) $n(0) orient right-down
$ns duplex-link-op $n(2) $n(0) orient right-up
$ns duplex-link-op $n(0) $n(3) orient right
$ns queue-limit $n(0) $n(3) 20

set tcp1 [new Agent/TCP/Vegas]
set sink1 [new Agent/TCPSink]
$ns attach-agent $n(1) $tcp1
$ns attach-agent $n(7) $sink1
$ns connect $tcp1 $sink1
$tcp1 set class_ 1
$tcp1 set packetSize_ 55
set ftp1 [new Application/FTP]
$ftp1 attach-agent $tcp1

set tcp2 [new Agent/TCP/Reno]
set sink2 [new Agent/TCPSink]
$ns attach-agent $n(2) $tcp2
$ns attach-agent $n(8) $sink2
$ns connect $tcp2 $sink2
$tcp2 set class_ 2
$tcp2 set packetSize_ 55
set ftp2 [new Application/FTP]
$ftp2 attach-agent $tcp2

set cwnd1 [open cwnd1.tr w]
$tcp1 attach $cwnd1
$tcp1 trace cwnd_
set cwnd2 [open cwnd2.tr w]
$tcp2 attach $cwnd2
$tcp2 trace cwnd_

$ns at 0.5 "$ftp1 start"
$ns at 1.0 "$ftp2 start"
$ns at 5.0 "$ftp1 stop"
$ns at 5.0 "$ftp2 stop"
$ns at 5.5 "finish"
$ns run
