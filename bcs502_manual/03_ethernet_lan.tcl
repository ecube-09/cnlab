set ns [new Simulator]
set trace [open lab3.tr w]
set nam [open lab3.nam w]
$ns trace-all $trace
$ns namtrace-all $nam

proc finish {} {
    global ns trace nam cwnd1 cwnd2
    $ns flush-trace
    close $trace
    close $nam
    close $cwnd1
    close $cwnd2
    exec nam lab3.nam &
    exit 0
}

for {set i 0} {$i <= 5} {incr i} { set n($i) [$ns node] }
$n(0) color magenta
$n(0) label src1
$n(2) color magenta
$n(2) label src2
$n(3) color blue
$n(3) label dest2
$n(5) color blue
$n(5) label dest1
$ns make-lan "$n(0) $n(1) $n(2) $n(3) $n(4)" 100Mb 100ms LL Queue/DropTail Mac/802_3
$ns duplex-link $n(4) $n(5) 1Mb 1ms DropTail

set tcp1 [new Agent/TCP]
set sink1 [new Agent/TCPSink]
$ns attach-agent $n(0) $tcp1
$ns attach-agent $n(5) $sink1
$ns connect $tcp1 $sink1
set ftp1 [new Application/FTP]
$ftp1 attach-agent $tcp1
$ftp1 set packetSize_ 500
$ftp1 set interval_ 0.0001

set tcp2 [new Agent/TCP]
set sink2 [new Agent/TCPSink]
$ns attach-agent $n(2) $tcp2
$ns attach-agent $n(3) $sink2
$ns connect $tcp2 $sink2
set ftp2 [new Application/FTP]
$ftp2 attach-agent $tcp2
$ftp2 set packetSize_ 600
$ftp2 set interval_ 0.001

set cwnd1 [open file1.tr w]
$tcp1 attach $cwnd1
$tcp1 trace cwnd_ ;# Keep the underscore after cwnd.
set cwnd2 [open file2.tr w]
$tcp2 attach $cwnd2
$tcp2 trace cwnd_

$ns at 0.1 "$ftp1 start"
$ns at 5.0 "$ftp1 stop"
$ns at 7.0 "$ftp1 start"
$ns at 14.0 "$ftp1 stop"
$ns at 0.2 "$ftp2 start"
$ns at 8.0 "$ftp2 stop"
$ns at 10.0 "$ftp2 start"
$ns at 15.0 "$ftp2 stop"
$ns at 16.0 "finish"
$ns run
