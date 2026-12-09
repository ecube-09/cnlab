# Print time and congestion-window value from an NS-2 trace.
$6 == "cwnd_" { printf("%f\t%f\n", $1, $7) }
