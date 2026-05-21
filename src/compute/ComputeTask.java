package compute;

import java.io.Serializable;

public interface ComputeTask<T> extends Serializable {
    T calculate();
}