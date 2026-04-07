import sys


def main() -> None:
    """Read exactly three integers from stdin: t a b.

    Output only the numeric result for t==1 (sum) or t==2 (xor).
    Any invalid or incomplete input produces no output.
    """
    data = sys.stdin.read().strip().split()
    if len(data) < 3:
        return
    try:
        t, a, b = map(int, data[:3])
    except ValueError:
        return

    if t == 1:
        print(a + b)
    elif t == 2:
        print(a ^ b)


if __name__ == "__main__":
    main()