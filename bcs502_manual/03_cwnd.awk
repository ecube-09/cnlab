# cwnd_ has no space; print time and window with a newline.
$6 == "cwnd_" { printf("%f\t%f\n", $1, $7) }
